package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.text.Text;

/** The record of a default sweep slot and its current status. */
public final class DefaultSweepSlot {
    private final String code;
    private String title;
    private int sequence;
    private String timezone;
    private String category;
    private final String glAccount;
    private DefaultSweepSlotStatus status;

    public DefaultSweepSlot(
            String code,
            String title,
            int sequence,
            String timezone,
            String category,
            String glAccount,
            DefaultSweepSlotStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.timezone = timezone;
        this.category = category;
        this.glAccount = glAccount;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public DefaultSweepSlotStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSweepSlotStatus status) {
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

    public boolean canMoveTo(DefaultSweepSlotStatus next) {
        switch (status) {
            case NEW -> {
                return next == DefaultSweepSlotStatus.QUEUED || next == DefaultSweepSlotStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultSweepSlotStatus.DONE;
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

    public void moveTo(DefaultSweepSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default sweep slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public DefaultSweepSlot copy() {
        return new DefaultSweepSlot(code, title, sequence, timezone, category, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
