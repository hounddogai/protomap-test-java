package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;

/** A schedule quota as the schedule team keeps it. */
public final class ScheduleQuota {
    private String code;
    private final String title;
    private int updatedAt;
    private String name;
    private int createdAt;
    private ScheduleQuotaStatus status;

    public ScheduleQuota(
            String code,
            String title,
            int updatedAt,
            String name,
            int createdAt,
            ScheduleQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.name = name;
        this.createdAt = createdAt;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public ScheduleQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleQuotaStatus status) {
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

    public boolean canMoveTo(ScheduleQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScheduleQuotaStatus.READY || next == ScheduleQuotaStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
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

    public void moveTo(ScheduleQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) updatedAt - (double) createdAt) * 100.0) / 100.0;
    }

    public ScheduleQuota copy() {
        return new ScheduleQuota(code, title, updatedAt, name, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
