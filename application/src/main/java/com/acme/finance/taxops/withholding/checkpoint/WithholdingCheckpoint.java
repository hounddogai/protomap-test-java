package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.text.Text;

/** A withholding checkpoint. Its code is unique within a tenant. */
public final class WithholdingCheckpoint {
    private final String code;
    private String name;
    private final boolean archived;
    private String channel;
    private final int quantity;
    private final double score;
    private WithholdingCheckpointStatus status;

    public WithholdingCheckpoint(
            String code,
            String name,
            boolean archived,
            String channel,
            int quantity,
            double score,
            WithholdingCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.channel = channel;
        this.quantity = quantity;
        this.score = score;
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

    public boolean isArchived() {
        return archived;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getScore() {
        return score;
    }

    public WithholdingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingCheckpointStatus status) {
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

    public boolean canMoveTo(WithholdingCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == WithholdingCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedValue() {
        return Math.round((double) quantity * score * 100.0) / 100.0;
    }

    public WithholdingCheckpoint copy() {
        return new WithholdingCheckpoint(code, name, archived, channel, quantity, score, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
