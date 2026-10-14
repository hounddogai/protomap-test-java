package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;

/** A template audit as the template team keeps it. */
public final class TemplateAudit {
    private String code;
    private String name;
    private final double rate;
    private final int attempts;
    private int updatedAt;
    private final String locale;
    private TemplateAuditStatus status;

    public TemplateAudit(
            String code,
            String name,
            double rate,
            int attempts,
            int updatedAt,
            String locale,
            TemplateAuditStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.attempts = attempts;
        this.updatedAt = updatedAt;
        this.locale = locale;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLocale() {
        return locale;
    }

    public TemplateAuditStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateAuditStatus status) {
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

    public boolean canMoveTo(TemplateAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TemplateAuditStatus.RUNNING || next == TemplateAuditStatus.DONE;
            }
            case RUNNING -> {
                return next == TemplateAuditStatus.DONE || next == TemplateAuditStatus.FAILED;
            }
            case DONE -> {
                return next == TemplateAuditStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TemplateAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((rate - (double) attempts) * 100.0) / 100.0;
    }

    public TemplateAudit copy() {
        return new TemplateAudit(code, name, rate, attempts, updatedAt, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
