package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A elimination agreement. Its code is unique within a tenant. */
public final class EliminationAgreement {
    private final String code;
    private final String title;
    private final String locale;
    private final int retries;
    private final int tenorDays;
    private final Map<String, String> attributes;
    private EliminationAgreementStatus status;

    public EliminationAgreement(
            String code,
            String title,
            String locale,
            int retries,
            int tenorDays,
            Map<String, String> attributes,
            EliminationAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public int getRetries() {
        return retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public EliminationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == EliminationAgreementStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(EliminationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedLoad() {
        return Math.round((double) tenorDays * (double) retries * 100.0) / 100.0;
    }

    public EliminationAgreement copy() {
        return new EliminationAgreement(code, title, locale, retries, tenorDays, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
