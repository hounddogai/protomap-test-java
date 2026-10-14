package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a validation claim and its current status. */
public final class ValidationClaim {
    private String code;
    private String label;
    private String reviewer;
    private final double rate;
    private int version;
    private String country;
    private final int batchSize;
    private final double weight;
    private final int sequence;
    private final double discount;
    private final String counterparty;
    private ValidationClaimStatus status;

    public ValidationClaim(
            String code,
            String label,
            String reviewer,
            double rate,
            int version,
            String country,
            int batchSize,
            double weight,
            int sequence,
            double discount,
            String counterparty,
            ValidationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.rate = rate;
        this.version = version;
        this.country = country;
        this.batchSize = batchSize;
        this.weight = weight;
        this.sequence = sequence;
        this.discount = discount;
        this.counterparty = counterparty;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getRate() {
        return rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getWeight() {
        return weight;
    }

    public int getSequence() {
        return sequence;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ValidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationClaimStatus status) {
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

    public boolean canMoveTo(ValidationClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationClaimStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ValidationClaimStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round((double) batchSize * weight * 100.0) / 100.0;
    }

    public ValidationClaim copy() {
        return new ValidationClaim(
                code,
                label,
                reviewer,
                rate,
                version,
                country,
                batchSize,
                weight,
                sequence,
                discount,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
