package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.text.Text;

/** The record of a fallback withholding slot and its current status. */
public final class FallbackWithholdingSlot {
    private String code;
    private String title;
    private final double minimum;
    private String channel;
    private final double cost;
    private int endsAt;
    private final String name;
    private FallbackWithholdingSlotStatus status;

    public FallbackWithholdingSlot(
            String code,
            String title,
            double minimum,
            String channel,
            double cost,
            int endsAt,
            String name,
            FallbackWithholdingSlotStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.channel = channel;
        this.cost = cost;
        this.endsAt = endsAt;
        this.name = name;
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

    public double getMinimum() {
        return minimum;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCost() {
        return cost;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getName() {
        return name;
    }

    public FallbackWithholdingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackWithholdingSlotStatus status) {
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

    public boolean canMoveTo(FallbackWithholdingSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackWithholdingSlotStatus.SCHEDULED || next == FallbackWithholdingSlotStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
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

    public void moveTo(FallbackWithholdingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback withholding slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fallback withholding slot", code);
    }

    public double weightedTotal() {
        return Math.round(((double) endsAt + minimum) * 100.0) / 100.0;
    }

    public FallbackWithholdingSlot copy() {
        return new FallbackWithholdingSlot(code, title, minimum, channel, cost, endsAt, name, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
