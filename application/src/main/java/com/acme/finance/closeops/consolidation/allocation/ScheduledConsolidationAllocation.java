package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.text.Text;

/** A scheduled consolidation allocation. Its code is unique within a tenant. */
public final class ScheduledConsolidationAllocation {
    private String code;
    private final String name;
    private double maximum;
    private String ownerId;
    private final double taxRate;
    private String checksum;
    private final String source;
    private final double rate;
    private final double weight;
    private ScheduledConsolidationAllocationStatus status;

    public ScheduledConsolidationAllocation(
            String code,
            String name,
            double maximum,
            String ownerId,
            double taxRate,
            String checksum,
            String source,
            double rate,
            double weight,
            ScheduledConsolidationAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.ownerId = ownerId;
        this.taxRate = taxRate;
        this.checksum = checksum;
        this.source = source;
        this.rate = rate;
        this.weight = weight;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getSource() {
        return source;
    }

    public double getRate() {
        return rate;
    }

    public double getWeight() {
        return weight;
    }

    public ScheduledConsolidationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledConsolidationAllocationStatus status) {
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

    public boolean canMoveTo(ScheduledConsolidationAllocationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledConsolidationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled consolidation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round(maximum * taxRate * 100.0) / 100.0;
    }

    public ScheduledConsolidationAllocation copy() {
        return new ScheduledConsolidationAllocation(
                code,
                name,
                maximum,
                ownerId,
                taxRate,
                checksum,
                source,
                rate,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
