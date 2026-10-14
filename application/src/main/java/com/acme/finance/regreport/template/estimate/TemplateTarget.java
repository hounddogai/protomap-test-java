package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a template target and its current status. */
public final class TemplateTarget {
    private final String code;
    private final String title;
    private final double principal;
    private final String counterparty;
    private final String reviewer;
    private int expiresAt;
    private final String phone;
    private final double margin;
    private TemplateTargetStatus status;

    public TemplateTarget(
            String code,
            String title,
            double principal,
            String counterparty,
            String reviewer,
            int expiresAt,
            String phone,
            double margin,
            TemplateTargetStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.counterparty = counterparty;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
        this.phone = phone;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getPhone() {
        return phone;
    }

    public double getMargin() {
        return margin;
    }

    public TemplateTargetStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateTargetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == TemplateTargetStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == TemplateTargetStatus.RESOLVED || next == TemplateTargetStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == TemplateTargetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TemplateTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveTotal() {
        return Math.round(margin * principal * 100.0) / 100.0;
    }

    public TemplateTarget copy() {
        return new TemplateTarget(code, title, principal, counterparty, reviewer, expiresAt, phone, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
