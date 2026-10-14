package com.acme.finance.closeops.accrual.window;

import com.acme.finance.kit.text.Text;

/** The record of a rolling accrual window and its current status. */
public final class RollingAccrualWindow {
    private final String code;
    private String name;
    private int version;
    private final String locale;
    private String channel;
    private final boolean visible;
    private final String phone;
    private final int priority;
    private final String ledgerCode;
    private RollingAccrualWindowStatus status;

    public RollingAccrualWindow(
            String code,
            String name,
            int version,
            String locale,
            String channel,
            boolean visible,
            String phone,
            int priority,
            String ledgerCode,
            RollingAccrualWindowStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.locale = locale;
        this.channel = channel;
        this.visible = visible;
        this.phone = phone;
        this.priority = priority;
        this.ledgerCode = ledgerCode;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getPhone() {
        return phone;
    }

    public int getPriority() {
        return priority;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public RollingAccrualWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RollingAccrualWindowStatus status) {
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

    public boolean canMoveTo(RollingAccrualWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == RollingAccrualWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RollingAccrualWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling accrual window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling accrual window", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) version - (double) priority) * 100.0) / 100.0;
    }

    public RollingAccrualWindow copy() {
        return new RollingAccrualWindow(
                code,
                name,
                version,
                locale,
                channel,
                visible,
                phone,
                priority,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
