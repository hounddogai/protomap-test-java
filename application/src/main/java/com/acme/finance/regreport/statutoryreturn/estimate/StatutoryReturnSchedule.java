package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.text.Text;

/** A statutory return schedule as the statutory return team keeps it. */
public final class StatutoryReturnSchedule {
    private final String code;
    private final String name;
    private final String summary;
    private final String contactEmail;
    private final String glAccount;
    private final String entityCode;
    private final double floorValue;
    private final String description;
    private StatutoryReturnScheduleStatus status;

    public StatutoryReturnSchedule(
            String code,
            String name,
            String summary,
            String contactEmail,
            String glAccount,
            String entityCode,
            double floorValue,
            String description,
            StatutoryReturnScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.floorValue = floorValue;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getDescription() {
        return description;
    }

    public StatutoryReturnScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnScheduleStatus status) {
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

    public boolean canMoveTo(StatutoryReturnScheduleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == StatutoryReturnScheduleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return floorValue;
    }

    public StatutoryReturnSchedule copy() {
        return new StatutoryReturnSchedule(
                code,
                name,
                summary,
                contactEmail,
                glAccount,
                entityCode,
                floorValue,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
