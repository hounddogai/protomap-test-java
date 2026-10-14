package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;

/** The record of a template notice and its current status. */
public final class TemplateNotice {
    private final String code;
    private final String title;
    private int version;
    private final int retries;
    private final double principal;
    private final String counterparty;
    private final boolean approved;
    private final boolean pinned;
    private final String summary;
    private final double fxRate;
    private TemplateNoticeStatus status;

    public TemplateNotice(
            String code,
            String title,
            int version,
            int retries,
            double principal,
            String counterparty,
            boolean approved,
            boolean pinned,
            String summary,
            double fxRate,
            TemplateNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.retries = retries;
        this.principal = principal;
        this.counterparty = counterparty;
        this.approved = approved;
        this.pinned = pinned;
        this.summary = summary;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getRetries() {
        return retries;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public double getFxRate() {
        return fxRate;
    }

    public TemplateNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateNoticeStatus status) {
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

    public boolean canMoveTo(TemplateNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TemplateNoticeStatus.READY || next == TemplateNoticeStatus.DRAINING;
            }
            case READY -> {
                return next == TemplateNoticeStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "template notice", code);
    }

    public double effectiveExposure() {
        return Math.round(fxRate * (double) retries * 100.0) / 100.0;
    }

    public TemplateNotice copy() {
        return new TemplateNotice(
                code,
                title,
                version,
                retries,
                principal,
                counterparty,
                approved,
                pinned,
                summary,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
