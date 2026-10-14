package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;

/** One batched tax return group, with what the planners need to act on it. */
public final class BatchedTaxReturnGroup {
    private final String code;
    private String label;
    private String country;
    private double cost;
    private String checksum;
    private BatchedTaxReturnGroupStatus status;

    public BatchedTaxReturnGroup(
            String code,
            String label,
            String country,
            double cost,
            String checksum,
            BatchedTaxReturnGroupStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.cost = cost;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public BatchedTaxReturnGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedTaxReturnGroupStatus status) {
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

    public boolean canMoveTo(BatchedTaxReturnGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedTaxReturnGroupStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == BatchedTaxReturnGroupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedTaxReturnGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched tax return group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return cost;
    }

    public BatchedTaxReturnGroup copy() {
        return new BatchedTaxReturnGroup(code, label, country, cost, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
