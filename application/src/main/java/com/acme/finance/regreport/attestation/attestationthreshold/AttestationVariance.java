package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;

/** A attestation variance as the attestation team keeps it. */
public final class AttestationVariance {
    private String code;
    private final String name;
    private String phone;
    private final boolean visible;
    private String ledgerCode;
    private final int attempts;
    private AttestationVarianceStatus status;

    public AttestationVariance(
            String code,
            String name,
            String phone,
            boolean visible,
            String ledgerCode,
            int attempts,
            AttestationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.visible = visible;
        this.ledgerCode = ledgerCode;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public AttestationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AttestationVarianceStatus.ACTIVE;
            }
            case PENDING -> {
                return next == AttestationVarianceStatus.SUSPENDED || next == AttestationVarianceStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == AttestationVarianceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AttestationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation variance", code);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public AttestationVariance copy() {
        return new AttestationVariance(code, name, phone, visible, ledgerCode, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
