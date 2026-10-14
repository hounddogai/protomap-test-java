package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;

/** A scheduled amortization assignment as the amortization team keeps it. */
public final class ScheduledAmortizationAssignment {
    private String code;
    private final String title;
    private final int priority;
    private final int graceDays;
    private final int batchSize;
    private final int quantity;
    private int endsAt;
    private final double taxRate;
    private String locale;
    private String name;
    private final String reviewer;
    private ScheduledAmortizationAssignmentStatus status;

    public ScheduledAmortizationAssignment(
            String code,
            String title,
            int priority,
            int graceDays,
            int batchSize,
            int quantity,
            int endsAt,
            double taxRate,
            String locale,
            String name,
            String reviewer,
            ScheduledAmortizationAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.graceDays = graceDays;
        this.batchSize = batchSize;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.taxRate = taxRate;
        this.locale = locale;
        this.name = name;
        this.reviewer = reviewer;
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

    public int getPriority() {
        return priority;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public ScheduledAmortizationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAmortizationAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledAmortizationAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledAmortizationAssignmentStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ScheduledAmortizationAssignmentStatus.REJECTED || next == ScheduledAmortizationAssignmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAmortizationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled amortization assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round(((double) batchSize - (double) endsAt) * 100.0) / 100.0;
    }

    public ScheduledAmortizationAssignment copy() {
        return new ScheduledAmortizationAssignment(
                code,
                title,
                priority,
                graceDays,
                batchSize,
                quantity,
                endsAt,
                taxRate,
                locale,
                name,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
