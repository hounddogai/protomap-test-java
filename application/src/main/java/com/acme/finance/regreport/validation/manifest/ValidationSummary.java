package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.text.Text;

/** A validation summary as the validation team keeps it. */
public final class ValidationSummary {
    private final String code;
    private final String label;
    private final String costCenter;
    private int endsAt;
    private final boolean visible;
    private final int tenorDays;
    private final int durationMinutes;
    private final boolean pinned;
    private ValidationSummaryStatus status;

    public ValidationSummary(
            String code,
            String label,
            String costCenter,
            int endsAt,
            boolean visible,
            int tenorDays,
            int durationMinutes,
            boolean pinned,
            ValidationSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.endsAt = endsAt;
        this.visible = visible;
        this.tenorDays = tenorDays;
        this.durationMinutes = durationMinutes;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ValidationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ValidationSummaryStatus.REOPENED || next == ValidationSummaryStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ValidationSummaryStatus.REOPENED || next == ValidationSummaryStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "validation summary", code);
    }

    public double adjustedLoad() {
        return Math.round((double) tenorDays * (double) endsAt * 100.0) / 100.0;
    }

    public ValidationSummary copy() {
        return new ValidationSummary(
                code,
                label,
                costCenter,
                endsAt,
                visible,
                tenorDays,
                durationMinutes,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
