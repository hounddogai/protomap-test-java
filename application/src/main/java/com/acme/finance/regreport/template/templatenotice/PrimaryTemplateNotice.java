package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;

/** One primary template notice, with what the planners need to act on it. */
public final class PrimaryTemplateNotice {
    private String code;
    private final String label;
    private String country;
    private final String counterparty;
    private final int durationMinutes;
    private final boolean active;
    private PrimaryTemplateNoticeStatus status;

    public PrimaryTemplateNotice(
            String code,
            String label,
            String country,
            String counterparty,
            int durationMinutes,
            boolean active,
            PrimaryTemplateNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.counterparty = counterparty;
        this.durationMinutes = durationMinutes;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public PrimaryTemplateNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryTemplateNoticeStatus status) {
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

    public boolean canMoveTo(PrimaryTemplateNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryTemplateNoticeStatus.VALIDATED || next == PrimaryTemplateNoticeStatus.RETIRED;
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

    public void moveTo(PrimaryTemplateNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary template notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public PrimaryTemplateNotice copy() {
        return new PrimaryTemplateNotice(code, label, country, counterparty, durationMinutes, active, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
