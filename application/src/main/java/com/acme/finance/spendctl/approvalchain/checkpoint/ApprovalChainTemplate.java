package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.text.Text;

/** A approval chain template. Its code is unique within a tenant. */
public final class ApprovalChainTemplate {
    private final String code;
    private String name;
    private final String channel;
    private String summary;
    private final double margin;
    private final int batchSize;
    private double ratio;
    private ApprovalChainTemplateStatus status;

    public ApprovalChainTemplate(
            String code,
            String name,
            String channel,
            String summary,
            double margin,
            int batchSize,
            double ratio,
            ApprovalChainTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.summary = summary;
        this.margin = margin;
        this.batchSize = batchSize;
        this.ratio = ratio;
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

    public String getChannel() {
        return channel;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getMargin() {
        return margin;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public ApprovalChainTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainTemplateStatus status) {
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

    public boolean canMoveTo(ApprovalChainTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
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

    public void moveTo(ApprovalChainTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((ratio - (double) batchSize) * 100.0) / 100.0;
    }

    public ApprovalChainTemplate copy() {
        return new ApprovalChainTemplate(code, name, channel, summary, margin, batchSize, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
