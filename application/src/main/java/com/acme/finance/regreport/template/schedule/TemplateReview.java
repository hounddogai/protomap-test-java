package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.text.Text;

/** One template review, with what the planners need to act on it. */
public final class TemplateReview {
    private String code;
    private String name;
    private int startsAt;
    private final double ceiling;
    private String fiscalPeriod;
    private int expiresAt;
    private String segment;
    private TemplateReviewStatus status;

    public TemplateReview(
            String code,
            String name,
            int startsAt,
            double ceiling,
            String fiscalPeriod,
            int expiresAt,
            String segment,
            TemplateReviewStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.ceiling = ceiling;
        this.fiscalPeriod = fiscalPeriod;
        this.expiresAt = expiresAt;
        this.segment = segment;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public TemplateReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateReviewStatus status) {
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

    public boolean canMoveTo(TemplateReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TemplateReviewStatus.REJECTED || next == TemplateReviewStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == TemplateReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TemplateReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "template review", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) startsAt - ceiling) * 100.0) / 100.0;
    }

    public TemplateReview copy() {
        return new TemplateReview(code, name, startsAt, ceiling, fiscalPeriod, expiresAt, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
