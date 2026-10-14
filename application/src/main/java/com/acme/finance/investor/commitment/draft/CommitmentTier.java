package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.text.Text;

/** A commitment tier. Its code is unique within a tenant. */
public final class CommitmentTier {
    private String code;
    private final String label;
    private final String entityCode;
    private int endsAt;
    private final double maximum;
    private final String country;
    private int sequence;
    private final String fiscalPeriod;
    private CommitmentTierStatus status;

    public CommitmentTier(
            String code,
            String label,
            String entityCode,
            int endsAt,
            double maximum,
            String country,
            int sequence,
            String fiscalPeriod,
            CommitmentTierStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.endsAt = endsAt;
        this.maximum = maximum;
        this.country = country;
        this.sequence = sequence;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCountry() {
        return country;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public CommitmentTierStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentTierStatus status) {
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

    public boolean canMoveTo(CommitmentTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CommitmentTierStatus.REVOKED || next == CommitmentTierStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CommitmentTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round(maximum * (double) endsAt * 100.0) / 100.0;
    }

    public CommitmentTier copy() {
        return new CommitmentTier(code, label, entityCode, endsAt, maximum, country, sequence, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
