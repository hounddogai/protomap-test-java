package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a distribution mapping and its current status. */
public final class DistributionMapping {
    private final String code;
    private final String title;
    private final int priority;
    private final int tenorDays;
    private final double minimum;
    private final String reviewer;
    private final String phone;
    private DistributionMappingStatus status;

    public DistributionMapping(
            String code,
            String title,
            int priority,
            int tenorDays,
            double minimum,
            String reviewer,
            String phone,
            DistributionMappingStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.tenorDays = tenorDays;
        this.minimum = minimum;
        this.reviewer = reviewer;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getPhone() {
        return phone;
    }

    public DistributionMappingStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionMappingStatus status) {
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

    public boolean canMoveTo(DistributionMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == DistributionMappingStatus.RUNNING;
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
                return next == DistributionMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DistributionMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedTotal() {
        return Math.round(((double) priority + minimum) * 100.0) / 100.0;
    }

    public DistributionMapping copy() {
        return new DistributionMapping(code, title, priority, tenorDays, minimum, reviewer, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
