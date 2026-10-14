package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.text.Text;

/** A covenant summary. Its code is unique within a tenant. */
public final class CovenantSummary {
    private final String code;
    private String title;
    private int updatedAt;
    private String source;
    private String channel;
    private final String fiscalPeriod;
    private final String ledgerCode;
    private final int priority;
    private final double score;
    private CovenantSummaryStatus status;

    public CovenantSummary(
            String code,
            String title,
            int updatedAt,
            String source,
            String channel,
            String fiscalPeriod,
            String ledgerCode,
            int priority,
            double score,
            CovenantSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.source = source;
        this.channel = channel;
        this.fiscalPeriod = fiscalPeriod;
        this.ledgerCode = ledgerCode;
        this.priority = priority;
        this.score = score;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getPriority() {
        return priority;
    }

    public double getScore() {
        return score;
    }

    public CovenantSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CovenantSummaryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CovenantSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "covenant summary", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) updatedAt - (double) priority) * 100.0) / 100.0;
    }

    public CovenantSummary copy() {
        return new CovenantSummary(
                code,
                title,
                updatedAt,
                source,
                channel,
                fiscalPeriod,
                ledgerCode,
                priority,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
