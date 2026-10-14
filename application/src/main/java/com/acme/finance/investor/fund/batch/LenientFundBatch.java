package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.text.Text;

/** The record of a lenient fund batch and its current status. */
public final class LenientFundBatch {
    private final String code;
    private String name;
    private String source;
    private String invoiceRef;
    private final String channel;
    private final boolean visible;
    private final String region;
    private final double score;
    private LenientFundBatchStatus status;

    public LenientFundBatch(
            String code,
            String name,
            String source,
            String invoiceRef,
            String channel,
            boolean visible,
            String region,
            double score,
            LenientFundBatchStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.visible = visible;
        this.region = region;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getRegion() {
        return region;
    }

    public double getScore() {
        return score;
    }

    public LenientFundBatchStatus getStatus() {
        return status;
    }

    public void setStatus(LenientFundBatchStatus status) {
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

    public boolean canMoveTo(LenientFundBatchStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientFundBatchStatus.QUEUED || next == LenientFundBatchStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientFundBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient fund batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public LenientFundBatch copy() {
        return new LenientFundBatch(code, name, source, invoiceRef, channel, visible, region, score, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
