package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;

/** One statutory return profile, with what the planners need to act on it. */
public final class StatutoryReturnProfile {
    private String code;
    private final String name;
    private String locale;
    private int startsAt;
    private double principal;
    private final String entityCode;
    private final String ledgerCode;
    private StatutoryReturnProfileStatus status;

    public StatutoryReturnProfile(
            String code,
            String name,
            String locale,
            int startsAt,
            double principal,
            String entityCode,
            String ledgerCode,
            StatutoryReturnProfileStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.startsAt = startsAt;
        this.principal = principal;
        this.entityCode = entityCode;
        this.ledgerCode = ledgerCode;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public StatutoryReturnProfileStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnProfileStatus status) {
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

    public boolean canMoveTo(StatutoryReturnProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StatutoryReturnProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "statutory return profile", code);
    }

    public double projectedLoad() {
        return Math.round((double) startsAt * principal * 100.0) / 100.0;
    }

    public StatutoryReturnProfile copy() {
        return new StatutoryReturnProfile(code, name, locale, startsAt, principal, entityCode, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
