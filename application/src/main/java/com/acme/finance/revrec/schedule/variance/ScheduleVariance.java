package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.text.Text;

/** A schedule variance. Its code is unique within a tenant. */
public final class ScheduleVariance {
    private final String code;
    private final String name;
    private final double rate;
    private final String category;
    private final String ownerId;
    private final String checksum;
    private int updatedAt;
    private final String title;
    private final double budget;
    private ScheduleVarianceStatus status;

    public ScheduleVariance(
            String code,
            String name,
            double rate,
            String category,
            String ownerId,
            String checksum,
            int updatedAt,
            String title,
            double budget,
            ScheduleVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.category = category;
        this.ownerId = ownerId;
        this.checksum = checksum;
        this.updatedAt = updatedAt;
        this.title = title;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public String getCategory() {
        return category;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public ScheduleVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleVarianceStatus status) {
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

    public boolean canMoveTo(ScheduleVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ScheduleVarianceStatus.REVOKED;
            }
            case REVOKED -> {
                return next == ScheduleVarianceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round((budget + (double) updatedAt) * 100.0) / 100.0;
    }

    public ScheduleVariance copy() {
        return new ScheduleVariance(code, name, rate, category, ownerId, checksum, updatedAt, title, budget, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
