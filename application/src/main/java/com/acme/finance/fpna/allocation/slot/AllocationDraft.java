package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;

/** The record of a allocation draft and its current status. */
public final class AllocationDraft {
    private final String code;
    private final String label;
    private final String title;
    private final String channel;
    private final String timezone;
    private final int quantity;
    private AllocationDraftStatus status;

    public AllocationDraft(
            String code,
            String label,
            String title,
            String channel,
            String timezone,
            int quantity,
            AllocationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.channel = channel;
        this.timezone = timezone;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public AllocationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == AllocationDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public AllocationDraft copy() {
        return new AllocationDraft(code, label, title, channel, timezone, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
