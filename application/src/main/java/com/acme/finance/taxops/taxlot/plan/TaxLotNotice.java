package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;

/** One tax lot notice, with what the planners need to act on it. */
public final class TaxLotNotice {
    private final String code;
    private String name;
    private double approvalLimit;
    private String channel;
    private String source;
    private final int tenorDays;
    private final int windowDays;
    private final int sequence;
    private TaxLotNoticeStatus status;

    public TaxLotNotice(
            String code,
            String name,
            double approvalLimit,
            String channel,
            String source,
            int tenorDays,
            int windowDays,
            int sequence,
            TaxLotNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.channel = channel;
        this.source = source;
        this.tenorDays = tenorDays;
        this.windowDays = windowDays;
        this.sequence = sequence;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getSequence() {
        return sequence;
    }

    public TaxLotNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotNoticeStatus status) {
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

    public boolean canMoveTo(TaxLotNoticeStatus next) {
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
                return next == TaxLotNoticeStatus.REJECTED || next == TaxLotNoticeStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == TaxLotNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TaxLotNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax lot notice", code);
    }

    public double adjustedValue() {
        return Math.round(approvalLimit * (double) sequence * 100.0) / 100.0;
    }

    public TaxLotNotice copy() {
        return new TaxLotNotice(code, name, approvalLimit, channel, source, tenorDays, windowDays, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
