package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.text.Text;

/** One adaptive statutory return draft, with what the planners need to act on it. */
public final class AdaptiveStatutoryReturnDraft {
    private String code;
    private String label;
    private String phone;
    private final String fiscalPeriod;
    private final int tenorDays;
    private final int retries;
    private final String externalRef;
    private final int sequence;
    private final double cost;
    private AdaptiveStatutoryReturnDraftStatus status;

    public AdaptiveStatutoryReturnDraft(
            String code,
            String label,
            String phone,
            String fiscalPeriod,
            int tenorDays,
            int retries,
            String externalRef,
            int sequence,
            double cost,
            AdaptiveStatutoryReturnDraftStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.fiscalPeriod = fiscalPeriod;
        this.tenorDays = tenorDays;
        this.retries = retries;
        this.externalRef = externalRef;
        this.sequence = sequence;
        this.cost = cost;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getSequence() {
        return sequence;
    }

    public double getCost() {
        return cost;
    }

    public AdaptiveStatutoryReturnDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveStatutoryReturnDraftStatus status) {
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

    public boolean canMoveTo(AdaptiveStatutoryReturnDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(AdaptiveStatutoryReturnDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive statutory return draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) tenorDays + cost) * 100.0) / 100.0;
    }

    public AdaptiveStatutoryReturnDraft copy() {
        return new AdaptiveStatutoryReturnDraft(
                code,
                label,
                phone,
                fiscalPeriod,
                tenorDays,
                retries,
                externalRef,
                sequence,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
