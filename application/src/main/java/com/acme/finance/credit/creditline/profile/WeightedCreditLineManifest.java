package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.text.Text;

/** One weighted credit line manifest, with what the planners need to act on it. */
public final class WeightedCreditLineManifest {
    private String code;
    private String title;
    private String currency;
    private final boolean approved;
    private final String label;
    private final int quantity;
    private WeightedCreditLineManifestStatus status;

    public WeightedCreditLineManifest(
            String code,
            String title,
            String currency,
            boolean approved,
            String label,
            int quantity,
            WeightedCreditLineManifestStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.approved = approved;
        this.label = label;
        this.quantity = quantity;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public WeightedCreditLineManifestStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCreditLineManifestStatus status) {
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

    public boolean canMoveTo(WeightedCreditLineManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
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

    public void moveTo(WeightedCreditLineManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted credit line manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public WeightedCreditLineManifest copy() {
        return new WeightedCreditLineManifest(code, title, currency, approved, label, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
