package com.acme.finance.kit.flags;

/** Strategy decides whether a flag is on for a subject. */
public interface Strategy {
    boolean allows(String subject);
}
