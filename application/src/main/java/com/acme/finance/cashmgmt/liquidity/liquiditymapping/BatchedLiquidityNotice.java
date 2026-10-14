package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.text.Text;

/** One batched liquidity notice, with what the planners need to act on it. */
public final class BatchedLiquidityNotice {
    private final String code;
    private final String label;
    private final boolean pinned;
    private String channel;
    private final double principal;
    private BatchedLiquidityNoticeStatus status;

    public BatchedLiquidityNotice(
            String code,
            String label,
            boolean pinned,
            String channel,
            double principal,
            BatchedLiquidityNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.channel = channel;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getPrincipal() {
        return principal;
    }

    public BatchedLiquidityNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLiquidityNoticeStatus status) {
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

    public boolean canMoveTo(BatchedLiquidityNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(BatchedLiquidityNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched liquidity notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return principal;
    }

    public BatchedLiquidityNotice copy() {
        return new BatchedLiquidityNotice(code, label, pinned, channel, principal, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
