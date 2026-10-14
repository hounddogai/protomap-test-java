package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;

/** One tiered accrual manifest, with what the planners need to act on it. */
public final class TieredAccrualManifest {
    private final String code;
    private final String name;
    private final String glAccount;
    private String counterparty;
    private final boolean active;
    private final String summary;
    private double minimum;
    private TieredAccrualManifestStatus status;

    public TieredAccrualManifest(
            String code,
            String name,
            String glAccount,
            String counterparty,
            boolean active,
            String summary,
            double minimum,
            TieredAccrualManifestStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.counterparty = counterparty;
        this.active = active;
        this.summary = summary;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public boolean isActive() {
        return active;
    }

    public String getSummary() {
        return summary;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public TieredAccrualManifestStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAccrualManifestStatus status) {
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

    public boolean canMoveTo(TieredAccrualManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredAccrualManifestStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TieredAccrualManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered accrual manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return minimum;
    }

    public TieredAccrualManifest copy() {
        return new TieredAccrualManifest(code, name, glAccount, counterparty, active, summary, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
