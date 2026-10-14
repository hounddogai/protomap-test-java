package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A credit line digest as the credit line team keeps it. */
public final class CreditLineDigest {
    private final String code;
    private String name;
    private int endsAt;
    private double margin;
    private double cost;
    private String ledgerCode;
    private final List<String> tags;
    private CreditLineDigestStatus status;

    public CreditLineDigest(
            String code,
            String name,
            int endsAt,
            double margin,
            double cost,
            String ledgerCode,
            List<String> tags,
            CreditLineDigestStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.margin = margin;
        this.cost = cost;
        this.ledgerCode = ledgerCode;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public CreditLineDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineDigestStatus next) {
        switch (status) {
            case NEW -> {
                return next == CreditLineDigestStatus.DONE || next == CreditLineDigestStatus.FAILED;
            }
            case QUEUED -> {
                return next == CreditLineDigestStatus.RUNNING || next == CreditLineDigestStatus.FAILED;
            }
            case RUNNING -> {
                return next == CreditLineDigestStatus.DONE || next == CreditLineDigestStatus.FAILED;
            }
            case DONE -> {
                return next == CreditLineDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "credit line digest", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(((double) endsAt + margin) * 100.0) / 100.0;
    }

    public CreditLineDigest copy() {
        return new CreditLineDigest(code, name, endsAt, margin, cost, ledgerCode, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
