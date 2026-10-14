package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.text.Text;

/** One schedule rule, with what the planners need to act on it. */
public final class ScheduleRule {
    private final String code;
    private final String title;
    private final boolean approved;
    private int startsAt;
    private final int capacity;
    private double principal;
    private final int priority;
    private final String counterparty;
    private String summary;
    private final int graceDays;
    private ScheduleRuleStatus status;

    public ScheduleRule(
            String code,
            String title,
            boolean approved,
            int startsAt,
            int capacity,
            double principal,
            int priority,
            String counterparty,
            String summary,
            int graceDays,
            ScheduleRuleStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.startsAt = startsAt;
        this.capacity = capacity;
        this.principal = principal;
        this.priority = priority;
        this.counterparty = counterparty;
        this.summary = summary;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getPriority() {
        return priority;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public ScheduleRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleRuleStatus status) {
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

    public boolean canMoveTo(ScheduleRuleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduleRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "schedule rule", code);
    }

    public double projectedVolume() {
        return Math.round(((double) startsAt - (double) priority) * 100.0) / 100.0;
    }

    public ScheduleRule copy() {
        return new ScheduleRule(
                code,
                title,
                approved,
                startsAt,
                capacity,
                principal,
                priority,
                counterparty,
                summary,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
