package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;

/** One primary nav template, with what the planners need to act on it. */
public final class PrimaryNavTemplate {
    private final String code;
    private final String title;
    private final boolean approved;
    private final String glAccount;
    private final String phone;
    private final String source;
    private final double score;
    private final String entityCode;
    private PrimaryNavTemplateStatus status;

    public PrimaryNavTemplate(
            String code,
            String title,
            boolean approved,
            String glAccount,
            String phone,
            String source,
            double score,
            String entityCode,
            PrimaryNavTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.glAccount = glAccount;
        this.phone = phone;
        this.source = source;
        this.score = score;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public String getSource() {
        return source;
    }

    public double getScore() {
        return score;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public PrimaryNavTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryNavTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryNavTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryNavTemplateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == PrimaryNavTemplateStatus.PUBLISHED || next == PrimaryNavTemplateStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryNavTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary nav template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public PrimaryNavTemplate copy() {
        return new PrimaryNavTemplate(code, title, approved, glAccount, phone, source, score, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
