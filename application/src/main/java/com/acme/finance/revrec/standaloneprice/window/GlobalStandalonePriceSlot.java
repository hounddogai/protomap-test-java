package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;

/** The record of a global standalone price slot and its current status. */
public final class GlobalStandalonePriceSlot {
    private String code;
    private String name;
    private final double approvalLimit;
    private int version;
    private String phone;
    private final double margin;
    private GlobalStandalonePriceSlotStatus status;

    public GlobalStandalonePriceSlot(
            String code,
            String name,
            double approvalLimit,
            int version,
            String phone,
            double margin,
            GlobalStandalonePriceSlotStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.version = version;
        this.phone = phone;
        this.margin = margin;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getMargin() {
        return margin;
    }

    public GlobalStandalonePriceSlotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalStandalonePriceSlotStatus status) {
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

    public boolean canMoveTo(GlobalStandalonePriceSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == GlobalStandalonePriceSlotStatus.APPROVED;
            }
            case APPROVED -> {
                return next == GlobalStandalonePriceSlotStatus.REJECTED || next == GlobalStandalonePriceSlotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalStandalonePriceSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global standalone price slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round(margin * (double) version * 100.0) / 100.0;
    }

    public GlobalStandalonePriceSlot copy() {
        return new GlobalStandalonePriceSlot(code, name, approvalLimit, version, phone, margin, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
