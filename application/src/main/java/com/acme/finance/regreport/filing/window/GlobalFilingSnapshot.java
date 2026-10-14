package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.text.Text;

/** The record of a global filing snapshot and its current status. */
public final class GlobalFilingSnapshot {
    private final String code;
    private String title;
    private String phone;
    private final int valueDate;
    private final String unit;
    private int createdAt;
    private final String source;
    private final double ratio;
    private final int graceDays;
    private GlobalFilingSnapshotStatus status;

    public GlobalFilingSnapshot(
            String code,
            String title,
            String phone,
            int valueDate,
            String unit,
            int createdAt,
            String source,
            double ratio,
            int graceDays,
            GlobalFilingSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.valueDate = valueDate;
        this.unit = unit;
        this.createdAt = createdAt;
        this.source = source;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getUnit() {
        return unit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSource() {
        return source;
    }

    public double getRatio() {
        return ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public GlobalFilingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFilingSnapshotStatus status) {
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

    public boolean canMoveTo(GlobalFilingSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalFilingSnapshotStatus.REJECTED || next == GlobalFilingSnapshotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == GlobalFilingSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalFilingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global filing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) createdAt + (double) graceDays) * 100.0) / 100.0;
    }

    public GlobalFilingSnapshot copy() {
        return new GlobalFilingSnapshot(
                code,
                title,
                phone,
                valueDate,
                unit,
                createdAt,
                source,
                ratio,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
