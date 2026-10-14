package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.text.Text;

/** One default schedule variance, with what the planners need to act on it. */
public final class DefaultScheduleVariance {
    private String code;
    private String title;
    private final int limit;
    private final double amount;
    private final int capacity;
    private final int batchSize;
    private final String name;
    private final String glAccount;
    private final String costCenter;
    private final String notes;
    private DefaultScheduleVarianceStatus status;

    public DefaultScheduleVariance(
            String code,
            String title,
            int limit,
            double amount,
            int capacity,
            int batchSize,
            String name,
            String glAccount,
            String costCenter,
            String notes,
            DefaultScheduleVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.amount = amount;
        this.capacity = capacity;
        this.batchSize = batchSize;
        this.name = name;
        this.glAccount = glAccount;
        this.costCenter = costCenter;
        this.notes = notes;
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

    public int getLimit() {
        return limit;
    }

    public double getAmount() {
        return amount;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getNotes() {
        return notes;
    }

    public DefaultScheduleVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultScheduleVarianceStatus status) {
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

    public boolean canMoveTo(DefaultScheduleVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultScheduleVarianceStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == DefaultScheduleVarianceStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DefaultScheduleVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default schedule variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default schedule variance", code);
    }

    public double weightedVolume() {
        return Math.round((double) batchSize * amount * 100.0) / 100.0;
    }

    public DefaultScheduleVariance copy() {
        return new DefaultScheduleVariance(
                code,
                title,
                limit,
                amount,
                capacity,
                batchSize,
                name,
                glAccount,
                costCenter,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
