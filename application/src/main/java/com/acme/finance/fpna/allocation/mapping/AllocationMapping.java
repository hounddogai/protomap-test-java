package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a allocation mapping and its current status. */
public final class AllocationMapping {
    private final String code;
    private String label;
    private int updatedAt;
    private int revision;
    private final double maximum;
    private String checksum;
    private double budget;
    private final double minimum;
    private final double threshold;
    private String fiscalPeriod;
    private final double ratio;
    private AllocationMappingStatus status;

    public AllocationMapping(
            String code,
            String label,
            int updatedAt,
            int revision,
            double maximum,
            String checksum,
            double budget,
            double minimum,
            double threshold,
            String fiscalPeriod,
            double ratio,
            AllocationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.revision = revision;
        this.maximum = maximum;
        this.checksum = checksum;
        this.budget = budget;
        this.minimum = minimum;
        this.threshold = threshold;
        this.fiscalPeriod = fiscalPeriod;
        this.ratio = ratio;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getRatio() {
        return ratio;
    }

    public AllocationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationMappingStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AllocationMappingStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AllocationMappingStatus.DRAINING || next == AllocationMappingStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AllocationMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round((ratio - (double) updatedAt) * 100.0) / 100.0;
    }

    public AllocationMapping copy() {
        return new AllocationMapping(
                code,
                label,
                updatedAt,
                revision,
                maximum,
                checksum,
                budget,
                minimum,
                threshold,
                fiscalPeriod,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
