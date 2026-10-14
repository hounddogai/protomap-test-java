package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;

/** The record of a capital call assignment and its current status. */
public final class CapitalCallAssignment {
    private final String code;
    private String name;
    private int durationMinutes;
    private final String channel;
    private String counterparty;
    private final int graceDays;
    private int valueDate;
    private final String label;
    private final double maximum;
    private CapitalCallAssignmentStatus status;

    public CapitalCallAssignment(
            String code,
            String name,
            int durationMinutes,
            String channel,
            String counterparty,
            int graceDays,
            int valueDate,
            String label,
            double maximum,
            CapitalCallAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.channel = channel;
        this.counterparty = counterparty;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.label = label;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getChannel() {
        return channel;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public CapitalCallAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallAssignmentStatus status) {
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

    public boolean canMoveTo(CapitalCallAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == CapitalCallAssignmentStatus.RUNNING;
            }
            case QUEUED -> {
                return next == CapitalCallAssignmentStatus.DONE || next == CapitalCallAssignmentStatus.FAILED;
            }
            case RUNNING -> {
                return next == CapitalCallAssignmentStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capital call assignment", code);
    }

    public double weightedVolume() {
        return Math.round(maximum * (double) valueDate * 100.0) / 100.0;
    }

    public CapitalCallAssignment copy() {
        return new CapitalCallAssignment(
                code,
                name,
                durationMinutes,
                channel,
                counterparty,
                graceDays,
                valueDate,
                label,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
