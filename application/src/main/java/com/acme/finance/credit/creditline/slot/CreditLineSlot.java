package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.text.Text;

/** The record of a credit line slot and its current status. */
public final class CreditLineSlot {
    private final String code;
    private final String title;
    private final double minimum;
    private final double principal;
    private final int batchSize;
    private final boolean visible;
    private final String channel;
    private CreditLineSlotStatus status;

    public CreditLineSlot(
            String code,
            String title,
            double minimum,
            double principal,
            int batchSize,
            boolean visible,
            String channel,
            CreditLineSlotStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.principal = principal;
        this.batchSize = batchSize;
        this.visible = visible;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChannel() {
        return channel;
    }

    public CreditLineSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CreditLineSlotStatus.REVOKED || next == CreditLineSlotStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == CreditLineSlotStatus.REVOKED || next == CreditLineSlotStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedTotal() {
        return Math.round((principal - (double) batchSize) * 100.0) / 100.0;
    }

    public CreditLineSlot copy() {
        return new CreditLineSlot(code, title, minimum, principal, batchSize, visible, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
