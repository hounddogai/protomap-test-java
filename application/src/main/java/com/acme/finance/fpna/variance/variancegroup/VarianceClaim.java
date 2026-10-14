package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.text.Text;

/** A variance claim as the variance team keeps it. */
public final class VarianceClaim {
    private final String code;
    private final String label;
    private final String country;
    private final double interestRate;
    private final String name;
    private final boolean archived;
    private VarianceClaimStatus status;

    public VarianceClaim(
            String code,
            String label,
            String country,
            double interestRate,
            String name,
            boolean archived,
            VarianceClaimStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.interestRate = interestRate;
        this.name = name;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public VarianceClaimStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceClaimStatus status) {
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

    public boolean canMoveTo(VarianceClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == VarianceClaimStatus.PENDING || next == VarianceClaimStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == VarianceClaimStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VarianceClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return interestRate;
    }

    public VarianceClaim copy() {
        return new VarianceClaim(code, label, country, interestRate, name, archived, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
