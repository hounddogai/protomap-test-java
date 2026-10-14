package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.kit.text.Text;

/** The record of a attestation preference and its current status. */
public final class AttestationPreference {
    private final String code;
    private final String label;
    private final String region;
    private final double weight;
    private final int sequence;
    private final String glAccount;
    private final double amount;
    private AttestationPreferenceStatus status;

    public AttestationPreference(
            String code,
            String label,
            String region,
            double weight,
            int sequence,
            String glAccount,
            double amount,
            AttestationPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.weight = weight;
        this.sequence = sequence;
        this.glAccount = glAccount;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public double getWeight() {
        return weight;
    }

    public int getSequence() {
        return sequence;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getAmount() {
        return amount;
    }

    public AttestationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AttestationPreferenceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) sequence * amount * 100.0) / 100.0;
    }

    public AttestationPreference copy() {
        return new AttestationPreference(code, label, region, weight, sequence, glAccount, amount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
