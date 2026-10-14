package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.text.Text;

/** The record of a headcount plan summary and its current status. */
public final class HeadcountPlanSummary {
    private String code;
    private String title;
    private String description;
    private final int valueDate;
    private int endsAt;
    private final int createdAt;
    private HeadcountPlanSummaryStatus status;

    public HeadcountPlanSummary(
            String code,
            String title,
            String description,
            int valueDate,
            int endsAt,
            int createdAt,
            HeadcountPlanSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.valueDate = valueDate;
        this.endsAt = endsAt;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public HeadcountPlanSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanSummaryStatus status) {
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

    public boolean canMoveTo(HeadcountPlanSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == HeadcountPlanSummaryStatus.RUNNING || next == HeadcountPlanSummaryStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == HeadcountPlanSummaryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) valueDate * (double) endsAt * 100.0) / 100.0;
    }

    public HeadcountPlanSummary copy() {
        return new HeadcountPlanSummary(code, title, description, valueDate, endsAt, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
