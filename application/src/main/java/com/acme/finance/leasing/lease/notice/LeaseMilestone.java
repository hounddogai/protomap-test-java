package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;

/** A lease milestone as the lease team keeps it. */
public final class LeaseMilestone {
    private final String code;
    private final String label;
    private final String locale;
    private final String externalRef;
    private final String glAccount;
    private final String segment;
    private final String summary;
    private final int valueDate;
    private LeaseMilestoneStatus status;

    public LeaseMilestone(
            String code,
            String label,
            String locale,
            String externalRef,
            String glAccount,
            String segment,
            String summary,
            int valueDate,
            LeaseMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.externalRef = externalRef;
        this.glAccount = glAccount;
        this.segment = segment;
        this.summary = summary;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSegment() {
        return segment;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public LeaseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseMilestoneStatus status) {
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

    public boolean canMoveTo(LeaseMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LeaseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public LeaseMilestone copy() {
        return new LeaseMilestone(code, label, locale, externalRef, glAccount, segment, summary, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
