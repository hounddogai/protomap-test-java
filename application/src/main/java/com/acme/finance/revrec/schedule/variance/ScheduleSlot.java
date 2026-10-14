package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.text.Text;

/** The record of a schedule slot and its current status. */
public final class ScheduleSlot {
    private final String code;
    private String name;
    private final int valueDate;
    private final String source;
    private int updatedAt;
    private String externalRef;
    private final double exposure;
    private final String glAccount;
    private ScheduleSlotStatus status;

    public ScheduleSlot(
            String code,
            String name,
            int valueDate,
            String source,
            int updatedAt,
            String externalRef,
            double exposure,
            String glAccount,
            ScheduleSlotStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.source = source;
        this.updatedAt = updatedAt;
        this.externalRef = externalRef;
        this.exposure = exposure;
        this.glAccount = glAccount;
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

    public int getValueDate() {
        return valueDate;
    }

    public String getSource() {
        return source;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getExposure() {
        return exposure;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ScheduleSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleSlotStatus status) {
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

    public boolean canMoveTo(ScheduleSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ScheduleSlotStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ScheduleSlotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) valueDate - (double) updatedAt) * 100.0) / 100.0;
    }

    public ScheduleSlot copy() {
        return new ScheduleSlot(code, name, valueDate, source, updatedAt, externalRef, exposure, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
