package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;

/** A global accrual slot as the accrual team keeps it. */
public final class GlobalAccrualSlot {
    private String code;
    private String title;
    private final double margin;
    private int expiresAt;
    private String channel;
    private GlobalAccrualSlotStatus status;

    public GlobalAccrualSlot(
            String code,
            String title,
            double margin,
            int expiresAt,
            String channel,
            GlobalAccrualSlotStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.expiresAt = expiresAt;
        this.channel = channel;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public GlobalAccrualSlotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAccrualSlotStatus status) {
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

    public boolean canMoveTo(GlobalAccrualSlotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == GlobalAccrualSlotStatus.RUNNING || next == GlobalAccrualSlotStatus.DONE;
            }
            case RUNNING -> {
                return next == GlobalAccrualSlotStatus.FAILED;
            }
            case DONE -> {
                return next == GlobalAccrualSlotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(GlobalAccrualSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global accrual slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) expiresAt * margin * 100.0) / 100.0;
    }

    public GlobalAccrualSlot copy() {
        return new GlobalAccrualSlot(code, title, margin, expiresAt, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
