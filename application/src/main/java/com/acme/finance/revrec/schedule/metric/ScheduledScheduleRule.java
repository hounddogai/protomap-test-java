package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled schedule rule and its current status. */
public final class ScheduledScheduleRule {
    private String code;
    private final String name;
    private final String checksum;
    private int createdAt;
    private String ledgerCode;
    private final double margin;
    private int version;
    private ScheduledScheduleRuleStatus status;

    public ScheduledScheduleRule(
            String code,
            String name,
            String checksum,
            int createdAt,
            String ledgerCode,
            double margin,
            int version,
            ScheduledScheduleRuleStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.createdAt = createdAt;
        this.ledgerCode = ledgerCode;
        this.margin = margin;
        this.version = version;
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

    public String getChecksum() {
        return checksum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getMargin() {
        return margin;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public ScheduledScheduleRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledScheduleRuleStatus status) {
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

    public boolean canMoveTo(ScheduledScheduleRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduledScheduleRuleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ScheduledScheduleRuleStatus.PUBLISHED || next == ScheduledScheduleRuleStatus.RETIRED;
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

    public void moveTo(ScheduledScheduleRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled schedule rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "scheduled schedule rule", code);
    }

    public double projectedExposure() {
        return Math.round((double) createdAt * (double) version * 100.0) / 100.0;
    }

    public ScheduledScheduleRule copy() {
        return new ScheduledScheduleRule(code, name, checksum, createdAt, ledgerCode, margin, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
