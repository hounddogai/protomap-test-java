package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.text.Text;

/** A global attestation ledger as the attestation team keeps it. */
public final class GlobalAttestationLedger {
    private final String code;
    private final String name;
    private int version;
    private final String glAccount;
    private final String contactEmail;
    private final int attempts;
    private GlobalAttestationLedgerStatus status;

    public GlobalAttestationLedger(
            String code,
            String name,
            int version,
            String glAccount,
            String contactEmail,
            int attempts,
            GlobalAttestationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.glAccount = glAccount;
        this.contactEmail = contactEmail;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getAttempts() {
        return attempts;
    }

    public GlobalAttestationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAttestationLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalAttestationLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == GlobalAttestationLedgerStatus.REVOKED || next == GlobalAttestationLedgerStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalAttestationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global attestation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) version + (double) attempts) * 100.0) / 100.0;
    }

    public GlobalAttestationLedger copy() {
        return new GlobalAttestationLedger(code, name, version, glAccount, contactEmail, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
