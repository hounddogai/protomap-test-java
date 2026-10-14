package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;

/** The record of a pending sweep notice and its current status. */
public final class PendingSweepNotice {
    private final String code;
    private String name;
    private String phone;
    private final double floorValue;
    private String description;
    private PendingSweepNoticeStatus status;

    public PendingSweepNotice(
            String code,
            String name,
            String phone,
            double floorValue,
            String description,
            PendingSweepNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public PendingSweepNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PendingSweepNoticeStatus status) {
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

    public boolean canMoveTo(PendingSweepNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PendingSweepNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingSweepNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending sweep notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return floorValue;
    }

    public PendingSweepNotice copy() {
        return new PendingSweepNotice(code, name, phone, floorValue, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
