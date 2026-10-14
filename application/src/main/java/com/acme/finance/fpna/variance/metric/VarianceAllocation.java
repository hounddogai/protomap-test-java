package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.text.Text;

/** A variance allocation. Its code is unique within a tenant. */
public final class VarianceAllocation {
    private final String code;
    private String name;
    private String country;
    private final double minimum;
    private String segment;
    private final String ledgerCode;
    private final double maximum;
    private final double weight;
    private VarianceAllocationStatus status;

    public VarianceAllocation(
            String code,
            String name,
            String country,
            double minimum,
            String segment,
            String ledgerCode,
            double maximum,
            double weight,
            VarianceAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.minimum = minimum;
        this.segment = segment;
        this.ledgerCode = ledgerCode;
        this.maximum = maximum;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getWeight() {
        return weight;
    }

    public VarianceAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == VarianceAllocationStatus.FAILED;
            }
            case QUEUED -> {
                return next == VarianceAllocationStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == VarianceAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(VarianceAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round(weight * maximum * 100.0) / 100.0;
    }

    public VarianceAllocation copy() {
        return new VarianceAllocation(code, name, country, minimum, segment, ledgerCode, maximum, weight, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
