package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;

/** A schedule agreement as the schedule team keeps it. */
public final class ScheduleAgreement {
    private final String code;
    private String label;
    private final double weight;
    private final double fxRate;
    private String category;
    private int revision;
    private ScheduleAgreementStatus status;

    public ScheduleAgreement(
            String code,
            String label,
            double weight,
            double fxRate,
            String category,
            int revision,
            ScheduleAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.fxRate = fxRate;
        this.category = category;
        this.revision = revision;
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

    public double getWeight() {
        return weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ScheduleAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleAgreementStatus status) {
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

    public boolean canMoveTo(ScheduleAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduleAgreementStatus.DRAINING;
            }
            case READY -> {
                return next == ScheduleAgreementStatus.DRAINING;
            }
            case DRAINING -> {
                return next == ScheduleAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round((fxRate + weight) * 100.0) / 100.0;
    }

    public ScheduleAgreement copy() {
        return new ScheduleAgreement(code, label, weight, fxRate, category, revision, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
