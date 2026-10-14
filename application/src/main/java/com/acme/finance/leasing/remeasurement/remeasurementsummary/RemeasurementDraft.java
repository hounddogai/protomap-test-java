package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;

/** A remeasurement draft as the remeasurement team keeps it. */
public final class RemeasurementDraft {
    private String code;
    private final String name;
    private double score;
    private final boolean visible;
    private double principal;
    private int updatedAt;
    private double maximum;
    private RemeasurementDraftStatus status;

    public RemeasurementDraft(
            String code,
            String name,
            double score,
            boolean visible,
            double principal,
            int updatedAt,
            double maximum,
            RemeasurementDraftStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.visible = visible;
        this.principal = principal;
        this.updatedAt = updatedAt;
        this.maximum = maximum;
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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public RemeasurementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RemeasurementDraftStatus.COMPLETED || next == RemeasurementDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == RemeasurementDraftStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round((principal + (double) updatedAt) * 100.0) / 100.0;
    }

    public RemeasurementDraft copy() {
        return new RemeasurementDraft(code, name, score, visible, principal, updatedAt, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
