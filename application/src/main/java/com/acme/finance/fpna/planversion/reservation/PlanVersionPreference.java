package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a plan version preference and its current status. */
public final class PlanVersionPreference {
    private final String code;
    private final String name;
    private final String reviewer;
    private int batchSize;
    private int sequence;
    private double fxRate;
    private PlanVersionPreferenceStatus status;

    public PlanVersionPreference(
            String code,
            String name,
            String reviewer,
            int batchSize,
            int sequence,
            double fxRate,
            PlanVersionPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.batchSize = batchSize;
        this.sequence = sequence;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public PlanVersionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionPreferenceStatus status) {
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

    public boolean canMoveTo(PlanVersionPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PlanVersionPreferenceStatus.VALIDATED || next == PlanVersionPreferenceStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(PlanVersionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round((double) sequence * fxRate * 100.0) / 100.0;
    }

    public PlanVersionPreference copy() {
        return new PlanVersionPreference(code, name, reviewer, batchSize, sequence, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
