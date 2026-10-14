package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;

/** One template exception, with what the planners need to act on it. */
public final class TemplateException {
    private String code;
    private String title;
    private int expiresAt;
    private int valueDate;
    private final String externalRef;
    private TemplateExceptionStatus status;

    public TemplateException(
            String code,
            String title,
            int expiresAt,
            int valueDate,
            String externalRef,
            TemplateExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.valueDate = valueDate;
        this.externalRef = externalRef;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public TemplateExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TemplateExceptionStatus.ACTIVE || next == TemplateExceptionStatus.CLOSED;
            }
            case PENDING -> {
                return next == TemplateExceptionStatus.ACTIVE || next == TemplateExceptionStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == TemplateExceptionStatus.SUSPENDED || next == TemplateExceptionStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "template exception", code);
    }

    public double weightedExposure() {
        return Math.round((double) expiresAt * (double) valueDate * 100.0) / 100.0;
    }

    public TemplateException copy() {
        return new TemplateException(code, title, expiresAt, valueDate, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
