package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.text.Text;

/** The record of a sweep threshold and its current status. */
public final class SweepThreshold {
    private final String code;
    private String name;
    private double interestRate;
    private String label;
    private int startsAt;
    private final boolean approved;
    private final int endsAt;
    private final int batchSize;
    private SweepThresholdStatus status;

    public SweepThreshold(
            String code,
            String name,
            double interestRate,
            String label,
            int startsAt,
            boolean approved,
            int endsAt,
            int batchSize,
            SweepThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.label = label;
        this.startsAt = startsAt;
        this.approved = approved;
        this.endsAt = endsAt;
        this.batchSize = batchSize;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public SweepThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SweepThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SweepThresholdStatus.VALIDATED || next == SweepThresholdStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(interestRate * (double) batchSize * 100.0) / 100.0;
    }

    public SweepThreshold copy() {
        return new SweepThreshold(code, name, interestRate, label, startsAt, approved, endsAt, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
