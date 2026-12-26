package com.demo;

import java.security.SecureRandom;

/** Safe mirror of PredictableSeed (CWE-335): SecureRandom seeds itself from the OS. */
public class SafePredictableSeed {
    public long sessionId() {
        return new SecureRandom().nextLong();
    }
}
