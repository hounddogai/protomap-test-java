package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;

/** A submission segment as the submission team keeps it. */
public final class SubmissionSegment {
    private String code;
    private final String name;
    private double amount;
    private String channel;
    private String entityCode;
    private SubmissionSegmentStatus status;

    public SubmissionSegment(
            String code,
            String name,
            double amount,
            String channel,
            String entityCode,
            SubmissionSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.channel = channel;
        this.entityCode = entityCode;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public SubmissionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionSegmentStatus status) {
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

    public boolean canMoveTo(SubmissionSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SubmissionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission segment", code);
    }

    public double measuredValue() {
        return amount;
    }

    public SubmissionSegment copy() {
        return new SubmissionSegment(code, name, amount, channel, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
