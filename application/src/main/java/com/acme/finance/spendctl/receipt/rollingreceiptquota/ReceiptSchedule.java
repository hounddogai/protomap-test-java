package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.text.Text;

/** A receipt schedule as the receipt team keeps it. */
public final class ReceiptSchedule {
    private final String code;
    private String name;
    private final String externalRef;
    private int version;
    private int expiresAt;
    private final boolean active;
    private final String glAccount;
    private ReceiptScheduleStatus status;

    public ReceiptSchedule(
            String code,
            String name,
            String externalRef,
            int version,
            int expiresAt,
            boolean active,
            String glAccount,
            ReceiptScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.version = version;
        this.expiresAt = expiresAt;
        this.active = active;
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

    public String getExternalRef() {
        return externalRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ReceiptScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptScheduleStatus status) {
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

    public boolean canMoveTo(ReceiptScheduleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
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

    public void moveTo(ReceiptScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) expiresAt - (double) version) * 100.0) / 100.0;
    }

    public ReceiptSchedule copy() {
        return new ReceiptSchedule(code, name, externalRef, version, expiresAt, active, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
