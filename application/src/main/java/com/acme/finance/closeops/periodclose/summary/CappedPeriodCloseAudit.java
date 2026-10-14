package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.text.Text;

/** One capped period close audit, with what the planners need to act on it. */
public final class CappedPeriodCloseAudit {
    private String code;
    private final String name;
    private int revision;
    private final String summary;
    private String channel;
    private final double interestRate;
    private final boolean active;
    private final double margin;
    private CappedPeriodCloseAuditStatus status;

    public CappedPeriodCloseAudit(
            String code,
            String name,
            int revision,
            String summary,
            String channel,
            double interestRate,
            boolean active,
            double margin,
            CappedPeriodCloseAuditStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.summary = summary;
        this.channel = channel;
        this.interestRate = interestRate;
        this.active = active;
        this.margin = margin;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSummary() {
        return summary;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isActive() {
        return active;
    }

    public double getMargin() {
        return margin;
    }

    public CappedPeriodCloseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPeriodCloseAuditStatus status) {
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

    public boolean canMoveTo(CappedPeriodCloseAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedPeriodCloseAuditStatus.RUNNING;
            }
            case QUEUED -> {
                return next == CappedPeriodCloseAuditStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(CappedPeriodCloseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped period close audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedLoad() {
        return Math.round((interestRate - margin) * 100.0) / 100.0;
    }

    public CappedPeriodCloseAudit copy() {
        return new CappedPeriodCloseAudit(code, name, revision, summary, channel, interestRate, active, margin, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
