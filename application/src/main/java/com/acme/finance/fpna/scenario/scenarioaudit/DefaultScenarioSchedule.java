package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.text.Text;

/** A default scenario schedule. Its code is unique within a tenant. */
public final class DefaultScenarioSchedule {
    private String code;
    private String name;
    private String country;
    private int tenorDays;
    private final double taxRate;
    private String segment;
    private final int graceDays;
    private final String channel;
    private final String notes;
    private final String phone;
    private final String ledgerCode;
    private DefaultScenarioScheduleStatus status;

    public DefaultScenarioSchedule(
            String code,
            String name,
            String country,
            int tenorDays,
            double taxRate,
            String segment,
            int graceDays,
            String channel,
            String notes,
            String phone,
            String ledgerCode,
            DefaultScenarioScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.tenorDays = tenorDays;
        this.taxRate = taxRate;
        this.segment = segment;
        this.graceDays = graceDays;
        this.channel = channel;
        this.notes = notes;
        this.phone = phone;
        this.ledgerCode = ledgerCode;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public String getPhone() {
        return phone;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public DefaultScenarioScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultScenarioScheduleStatus status) {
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

    public boolean canMoveTo(DefaultScenarioScheduleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DefaultScenarioScheduleStatus.WARMING || next == DefaultScenarioScheduleStatus.DRAINING;
            }
            case WARMING -> {
                return next == DefaultScenarioScheduleStatus.DRAINING || next == DefaultScenarioScheduleStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultScenarioScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default scenario schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) graceDays - taxRate) * 100.0) / 100.0;
    }

    public DefaultScenarioSchedule copy() {
        return new DefaultScenarioSchedule(
                code,
                name,
                country,
                tenorDays,
                taxRate,
                segment,
                graceDays,
                channel,
                notes,
                phone,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
