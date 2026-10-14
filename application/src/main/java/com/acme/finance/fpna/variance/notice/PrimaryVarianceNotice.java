package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A primary variance notice as the variance team keeps it. */
public final class PrimaryVarianceNotice {
    private final String code;
    private final String title;
    private final int quantity;
    private final String source;
    private final int limit;
    private final String glAccount;
    private final String ledgerCode;
    private final String entityCode;
    private final List<String> tags;
    private final String checksum;
    private PrimaryVarianceNoticeStatus status;

    public PrimaryVarianceNotice(
            String code,
            String title,
            int quantity,
            String source,
            int limit,
            String glAccount,
            String ledgerCode,
            String entityCode,
            List<String> tags,
            String checksum,
            PrimaryVarianceNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.source = source;
        this.limit = limit;
        this.glAccount = glAccount;
        this.ledgerCode = ledgerCode;
        this.entityCode = entityCode;
        this.tags = tags;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getChecksum() {
        return checksum;
    }

    public PrimaryVarianceNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVarianceNoticeStatus status) {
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

    public boolean canMoveTo(PrimaryVarianceNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryVarianceNoticeStatus.PUBLISHED || next == PrimaryVarianceNoticeStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(PrimaryVarianceNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary variance notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round(((double) limit - (double) quantity) * 100.0) / 100.0;
    }

    public PrimaryVarianceNotice copy() {
        return new PrimaryVarianceNotice(
                code,
                title,
                quantity,
                source,
                limit,
                glAccount,
                ledgerCode,
                entityCode,
                tags,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
