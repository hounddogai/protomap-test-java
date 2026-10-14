package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;

/** One tiered cash position audit, with what the planners need to act on it. */
public final class TieredCashPositionAudit {
    private String code;
    private String title;
    private final String label;
    private String source;
    private final String channel;
    private final double score;
    private TieredCashPositionAuditStatus status;

    public TieredCashPositionAudit(
            String code,
            String title,
            String label,
            String source,
            String channel,
            double score,
            TieredCashPositionAuditStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.source = source;
        this.channel = channel;
        this.score = score;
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

    public String getLabel() {
        return label;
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

    public double getScore() {
        return score;
    }

    public TieredCashPositionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCashPositionAuditStatus status) {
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

    public boolean canMoveTo(TieredCashPositionAuditStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredCashPositionAuditStatus.SCHEDULED || next == TieredCashPositionAuditStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == TieredCashPositionAuditStatus.COMPLETED || next == TieredCashPositionAuditStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == TieredCashPositionAuditStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredCashPositionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered cash position audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public TieredCashPositionAudit copy() {
        return new TieredCashPositionAudit(code, title, label, source, channel, score, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
