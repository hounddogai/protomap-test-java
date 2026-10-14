package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.text.Text;

/** A pool score. Its code is unique within a tenant. */
public final class PoolScore {
    private final String code;
    private final String label;
    private final int tenorDays;
    private final String region;
    private final String phone;
    private final String title;
    private PoolScoreStatus status;

    public PoolScore(
            String code,
            String label,
            int tenorDays,
            String region,
            String phone,
            String title,
            PoolScoreStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.region = region;
        this.phone = phone;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getRegion() {
        return region;
    }

    public String getPhone() {
        return phone;
    }

    public String getTitle() {
        return title;
    }

    public PoolScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PoolScoreStatus status) {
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

    public boolean canMoveTo(PoolScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PoolScoreStatus.RUNNING;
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

    public void moveTo(PoolScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public PoolScore copy() {
        return new PoolScore(code, label, tenorDays, region, phone, title, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
